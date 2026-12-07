import { Component, inject, OnInit, signal } from '@angular/core';
import { GameService } from '../game-service';
import { GameDetails } from '../game-data';
import { ActivatedRoute } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-game-detail',
  imports: [CommonModule],
  templateUrl: './game-detail.html',
  styleUrl: './game-detail.css',
})
export class GameDetail implements OnInit {
  private service = inject(GameService);
  private route = inject(ActivatedRoute);
  game = signal<GameDetails | null>(null);

  ngOnInit() {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.service.findById(id).subscribe((response) => this.game.set(response));
  }
}
